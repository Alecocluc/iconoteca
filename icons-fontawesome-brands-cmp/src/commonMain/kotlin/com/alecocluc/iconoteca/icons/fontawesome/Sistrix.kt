package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Sistrix: ImageVector
    get() {
        if (_Sistrix != null) {
            return _Sistrix!!
        }
        _Sistrix = ImageVector.Builder(
            name = "Sistrix",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 449f)
                lineTo(301.2f, 300.2f)
                curveToRelative(20f, -27.9f, 31.9f, -62.2f, 31.9f, -99.2f)
                curveToRelative(0f, -93.1f, -74.7f, -168.9f, -166.5f, -168.9f)
                curveToRelative(-91.9f, -0.1f, -166.6f, 75.7f, -166.6f, 168.8f)
                reflectiveCurveTo(74.7f, 369.8f, 166.5f, 369.8f)
                curveToRelative(39.8f, 0f, 76.3f, -14.2f, 105f, -37.9f)
                lineTo(417.5f, 480f)
                lineTo(448f, 449f)
                close()
                moveTo(166.5f, 330.8f)
                curveToRelative(-70.6f, 0f, -128.1f, -58.3f, -128.1f, -129.9f)
                reflectiveCurveTo(95.9f, 71f, 166.5f, 71f)
                reflectiveCurveTo(294.6f, 129.3f, 294.6f, 200.9f)
                reflectiveCurveTo(237.2f, 330.8f, 166.5f, 330.8f)
                close()
            }
        }.build()
        return _Sistrix!!
    }

@Suppress("ObjectPropertyName")
private var _Sistrix: ImageVector? = null
