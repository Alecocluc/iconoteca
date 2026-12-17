package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sim24: ImageVector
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
                moveTo(9.75f, 10f)
                arcTo(2.75f, 2.75f, 0f, false, false, 7f, 12.75f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9.75f, 19f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17f, 16.25f)
                verticalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 14.25f, 10f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(8.5f, 12.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(12f)
                verticalLineTo(14f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.25f)
                close()
                moveToRelative(0f, 2.75f)
                horizontalLineTo(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(9.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(5f, 2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-0.75f)
                close()
                moveTo(7.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.55f, 5.46f, 22f, 7.25f, 22f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(9.29f)
                curveToRelative(0f, -0.87f, -0.34f, -1.7f, -0.95f, -2.3f)
                lineTo(15f, 2.95f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.3f, -0.95f)
                horizontalLineTo(7.25f)
                close()
                moveTo(5.5f, 5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.47f, 0f, 0.91f, 0.18f, 1.24f, 0.51f)
                lineTo(18f, 8.05f)
                curveToRelative(0.33f, 0.33f, 0.51f, 0.77f, 0.51f, 1.24f)
                verticalLineToRelative(9.46f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _Sim24!!
    }

@Suppress("ObjectPropertyName")
private var _Sim24: ImageVector? = null
