package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Presenter24: ImageVector
    get() {
        if (_Presenter24 != null) {
            return _Presenter24!!
        }
        _Presenter24 = ImageVector.Builder(
            name = "Presenter24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.51f, 1.3f)
                lineTo(16f, 17.72f)
                verticalLineToRelative(2.03f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-3.5f)
                curveTo(9.01f, 22f, 8f, 21f, 8f, 19.75f)
                verticalLineToRelative(-2.03f)
                lineTo(3.24f, 13.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.51f, -1.3f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(9.26f, 16.84f)
                curveToRelative(0.15f, 0.14f, 0.24f, 0.34f, 0.24f, 0.55f)
                verticalLineToRelative(2.36f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.36f)
                curveToRelative(0f, -0.2f, 0.09f, -0.4f, 0.24f, -0.55f)
                lineToRelative(3.6f, -3.34f)
                horizontalLineTo(5.66f)
                lineToRelative(3.6f, 3.34f)
                close()
                moveToRelative(5f, -7.84f)
                curveToRelative(1.15f, 0f, 2.1f, 0.88f, 2.23f, 2f)
                horizontalLineToRelative(-1.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.7f, -0.5f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.34f, 0f, -0.61f, 0.2f, -0.71f, 0.5f)
                horizontalLineTo(7.52f)
                curveToRelative(0.12f, -1.12f, 1.07f, -2f, 2.23f, -2f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _Presenter24!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter24: ImageVector? = null
