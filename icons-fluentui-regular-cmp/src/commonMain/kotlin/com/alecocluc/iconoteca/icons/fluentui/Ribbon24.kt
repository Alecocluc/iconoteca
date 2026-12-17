package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ribbon24: ImageVector
    get() {
        if (_Ribbon24 != null) {
            return _Ribbon24!!
        }
        _Ribbon24 = ImageVector.Builder(
            name = "Ribbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(7f, 7f, 0f, false, true, 5f, 11.9f)
                verticalLineToRelative(7.35f)
                curveToRelative(0f, 0.57f, -0.6f, 0.92f, -1.1f, 0.67f)
                lineToRelative(-0.08f, -0.06f)
                lineTo(12f, 19.18f)
                lineToRelative(-3.82f, 2.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.17f, -0.5f)
                verticalLineToRelative(-0.11f)
                lineTo(7f, 13.9f)
                arcTo(7f, 7f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(3.5f, 17.8f)
                verticalLineToRelative(-4.74f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -7f, 0f)
                verticalLineToRelative(4.74f)
                lineToRelative(3.07f, -2.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, -0.06f)
                lineToRelative(0.1f, 0.06f)
                lineToRelative(3.07f, 2.16f)
                verticalLineToRelative(-4.75f)
                verticalLineToRelative(4.75f)
                close()
                moveTo(12f, 3.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
            }
        }.build()
        return _Ribbon24!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon24: ImageVector? = null
