package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraAdd20: ImageVector
    get() {
        if (_CameraAdd20 != null) {
            return _CameraAdd20!!
        }
        _CameraAdd20 = ImageVector.Builder(
            name = "CameraAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.78f, 2.83f)
                curveToRelative(0.26f, -0.51f, 0.78f, -0.83f, 1.34f, -0.83f)
                horizontalLineToRelative(3.77f)
                curveToRelative(0.57f, 0f, 1.09f, 0.32f, 1.34f, 0.83f)
                lineTo(13.81f, 4f)
                horizontalLineToRelative(1.7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 6.5f)
                verticalLineToRelative(3.76f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -4.13f, -1.23f)
                arcToRelative(4f, 4f, 0f, true, false, -4.85f, 4.85f)
                arcTo(5.56f, 5.56f, 0f, false, false, 9.6f, 17f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(1.7f)
                lineToRelative(0.58f, -1.17f)
                close()
                moveTo(10f, 7f)
                arcToRelative(3f, 3f, 0f, false, true, 2.9f, 2.24f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -3.66f, 3.66f)
                arcTo(3f, 3f, 0f, false, true, 10f, 7f)
                close()
                moveToRelative(9f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _CameraAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraAdd20: ImageVector? = null
