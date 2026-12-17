package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageAdd20: ImageVector
    get() {
        if (_ImageAdd20 != null) {
            return _ImageAdd20!!
        }
        _ImageAdd20 = ImageVector.Builder(
            name = "ImageAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                close()
                moveTo(5.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.9f, -8f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, -0.2f, 1.25f, -0.56f, 1.74f)
                lineToRelative(-5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-5.4f, 5.3f)
                curveTo(3.22f, 15.25f, 3f, 14.64f, 3f, 14f)
                verticalLineToRelative(-3.6f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.6f, 2.5f, 0.6f)
                close()
                moveToRelative(7f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-8.23f, 7.45f)
                curveToRelative(0.49f, 0.35f, 1.08f, 0.55f, 1.73f, 0.55f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.24f, -0.2f, 1.73f, -0.55f)
                lineToRelative(-5.38f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-5.38f, 5.3f)
                close()
            }
        }.build()
        return _ImageAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAdd20: ImageVector? = null
