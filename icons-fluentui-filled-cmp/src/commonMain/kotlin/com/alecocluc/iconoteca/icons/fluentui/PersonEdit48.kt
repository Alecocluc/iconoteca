package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonEdit48: ImageVector
    get() {
        if (_PersonEdit48 != null) {
            return _PersonEdit48!!
        }
        _PersonEdit48 = ImageVector.Builder(
            name = "PersonEdit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(10.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.78f, 44f, 22f, 44f)
                curveToRelative(0f, -0.33f, 0.04f, -0.66f, 0.13f, -1f)
                lineToRelative(0.84f, -3.24f)
                arcToRelative(5f, 5f, 0f, false, true, 1.28f, -2.25f)
                lineTo(33.6f, 28f)
                horizontalLineTo(10.25f)
                close()
                moveToRelative(34.58f, -2.83f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -5.65f, 0.02f)
                lineToRelative(-13.5f, 13.72f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 1.35f)
                lineToRelative(-0.83f, 3.24f)
                arcToRelative(2f, 2f, 0f, false, false, 2.43f, 2.44f)
                lineToRelative(3.24f, -0.84f)
                arcToRelative(3f, 3f, 0f, false, false, 1.35f, -0.77f)
                lineTo(44.8f, 30.82f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 0.02f, -5.65f)
                close()
            }
        }.build()
        return _PersonEdit48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit48: ImageVector? = null
