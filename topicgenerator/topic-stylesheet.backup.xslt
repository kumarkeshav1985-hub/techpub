<?xml version="1.0"?>

<xsl:stylesheet xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:xs="http://www.w3.org/2001/XMLSchema" version="2.0" exclude-result-prefixes="#all">
    
    <xsl:param name="lang"/>

    <xsl:variable name="path"
        select="replace(substring-before(document-uri(.), tokenize(document-uri(.), '/')[last()]), '%20', ' ')"/>



    <xsl:template match="node() | @*">
        <xsl:copy>
            <xsl:apply-templates select="node() | @*"/>
        </xsl:copy>
    </xsl:template>

    <xsl:template name="replace-entity">
        <xsl:param name="column.value" as="xs:string"/>
        <xsl:param name="counter"/>
        <xsl:if test="$counter &lt; 12">
            <xsl:choose>
                <xsl:when test="contains($column.value, '&#x5C;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x5C;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x2F;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x2F;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x3A;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x3A;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x2A;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x2A;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x3F;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x3F;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x22;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x22;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x3C;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x3C;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x3E;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x3E;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '&#x7C;')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '&#x7C;', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, '[')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, '[', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:when test="contains($column.value, ']')">
                    <xsl:call-template name="replace-entity">
                        <xsl:with-param name="column.value"
                            select="normalize-space(translate($column.value, ']', ''))" as="xs:string"/>
                        <xsl:with-param name="counter" select="$counter + 1"/>
                    </xsl:call-template>
                </xsl:when>
                <xsl:otherwise>
                    <xsl:value-of select="normalize-space($column.value)"/>
                </xsl:otherwise>
            </xsl:choose>
        </xsl:if>
    </xsl:template>


    <xsl:template match="entries">
        <errors>
            <xsl:for-each-group
                select="entry[starts-with(normalize-space(column0), 'Topic')]/following-sibling::entry"
                group-by="normalize-space(column0)">
                
                
                <!-- Topic Container GUID -->
                
                    
                    <xsl:variable name="column1">
                        <xsl:call-template name="replace-entity">
                            <xsl:with-param name="column.value"
                                select="normalize-space(current-group()[1]/column1)"/>
                            <xsl:with-param name="counter" select="1"/>
                        </xsl:call-template>
                    </xsl:variable>
                    
                    <xsl:if test="normalize-space($column1)!=''">
                        <xsl:result-document
                            href="{concat($path, 'second-batch/', tokenize($column1, ' ')[1], '=GUID-', current-grouping-key(), '=1=', $lang, '=', '.xml')}"
                            method="xml" version="1.0" encoding="utf-8" standalone="no"
                            indent="yes" doctype-public="-//STLA//DTD DITA Topic//EN" doctype-system="stellantisTopic.dtd">
                            <xsl:processing-instruction name="ish">
                    <xsl:text> ishref="</xsl:text>
                    <xsl:value-of select="concat('GUID-', current-grouping-key())"/>
                    <xsl:text>" version="1" lang="</xsl:text><xsl:value-of select="$lang"/><xsl:text>"</xsl:text>
                </xsl:processing-instruction>
                            <topic id="{current-grouping-key()}" xml:lang="{$lang}">
                                <title>
                                    <textstring idPh="{normalize-space(current-group()[1]/column9)}"><xsl:value-of select="normalize-space(current-group()[1]/column8)"/></textstring>
                                    <lang-indep translate="no">:</lang-indep>
                                    <textstring idPh="{normalize-space(current-group()[1]/column12)}"><xsl:value-of select="normalize-space(current-group()[1]/column11)"/></textstring>
                                </title>
                                <body/>
                            </topic>
                        </xsl:result-document>
                        
                        <!-- .met file generation -->
                        <xsl:result-document
                            href="{concat($path, 'second-batch/', tokenize($column1, ' ')[1], '=GUID-', current-grouping-key(), '=1=', $lang, '=', '.met')}"
                            method="xml" version="1.0" encoding="utf-8" standalone="no"
                            indent="yes">
                            <ishobject ishref="{concat('GUID-', current-grouping-key())}" ishtype="ISHModule">
                                <ishfields>
                                    <ishfield name="FTITLE" level="logical" xml:space="preserve"><xsl:value-of select="current-group()[1]/column2/normalize-space(.)"/></ishfield>
                                    <ishfield name="DOC-LANGUAGE" level="lng" xml:space="preserve"><xsl:value-of select="$lang"/></ishfield>
                                    <ishfield name="FSTATUS" level="lng" xml:space="preserve" ishvaluetype="element">VSTATUSDRAFT</ishfield>
                                    <ishfield name="FAUTHOR" level="lng" xml:space="preserve" ishvaluetype="element">VUSERAUTOMATICCONTENTIMPORTER</ishfield>
                                    <ishfield name="FSTLAMETHODTYPE" level="version" xml:space="preserve" ishvaluetype="id"><xsl:value-of select="current-group()[1]/column3/normalize-space(.)"/></ishfield>
                                    <ishfield name="FSTLALOCATIONS" level="version" xml:space="preserve" ishvaluetype="id"><xsl:value-of select="current-group()[1]/column7/normalize-space(.)"/></ishfield>
                                </ishfields>
                            </ishobject>
                        </xsl:result-document>
                    </xsl:if>
                    
                    

            </xsl:for-each-group>
        </errors>
    </xsl:template>


</xsl:stylesheet>
