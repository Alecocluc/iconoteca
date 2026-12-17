package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraAdd20: ImageVector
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
                moveTo(8.12f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(6.2f, 4f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(5.1f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-8f)
                curveTo(3f, 5.67f, 3.68f, 5f, 4.5f, 5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(0.73f, -1.44f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8.12f, 3f)
                horizontalLineToRelative(3.77f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(0.72f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.28f)
                horizontalLineToRelative(2f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.1f)
                curveToRelative(0.35f, 0.19f, 0.69f, 0.4f, 1f, 0.66f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-1.7f)
                lineToRelative(-0.58f, -1.17f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.89f, 2f)
                horizontalLineTo(8.12f)
                close()
                moveTo(10f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, 3.88f, 3.03f)
                curveToRelative(-0.33f, 0.04f, -0.66f, 0.11f, -0.98f, 0.2f)
                arcToRelative(3f, 3f, 0f, true, false, -3.66f, 3.67f)
                curveToRelative(-0.1f, 0.32f, -0.17f, 0.65f, -0.2f, 0.98f)
                arcTo(4f, 4f, 0f, false, true, 10f, 6f)
                close()
                moveToRelative(9f, 8.5f)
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
