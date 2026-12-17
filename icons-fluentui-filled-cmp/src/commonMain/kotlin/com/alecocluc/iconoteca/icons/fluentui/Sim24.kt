package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sim24: ImageVector
    get() {
        if (_Sim24 != null) {
            return _Sim24!!
        }
        _Sim24 = ImageVector.Builder(
            name = "Sim24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.87f, 0f, 1.7f, 0.34f, 2.3f, 0.95f)
                lineTo(19.05f, 7f)
                curveToRelative(0.6f, 0.6f, 0.95f, 1.43f, 0.95f, 2.3f)
                verticalLineToRelative(9.46f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(7.75f, 14f)
                horizontalLineTo(12f)
                verticalLineToRelative(-3.25f)
                horizontalLineTo(9.25f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(14f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(12f)
                verticalLineTo(15.5f)
                horizontalLineTo(7.75f)
                close()
                moveToRelative(5.75f, 2.75f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _Sim24!!
    }

@Suppress("ObjectPropertyName")
private var _Sim24: ImageVector? = null
