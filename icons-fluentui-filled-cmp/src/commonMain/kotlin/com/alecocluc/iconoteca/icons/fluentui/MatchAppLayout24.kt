package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MatchAppLayout24: ImageVector
    get() {
        if (_MatchAppLayout24 != null) {
            return _MatchAppLayout24!!
        }
        _MatchAppLayout24 = ImageVector.Builder(
            name = "MatchAppLayout24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 8f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 16f, 2f, 15.22f, 2f, 14.25f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineTo(3.76f, 8f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(10.75f, 0f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(14.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.75f)
                close()
            }
        }.build()
        return _MatchAppLayout24!!
    }

@Suppress("ObjectPropertyName")
private var _MatchAppLayout24: ImageVector? = null
