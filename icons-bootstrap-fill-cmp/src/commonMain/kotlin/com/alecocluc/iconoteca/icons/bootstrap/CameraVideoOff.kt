package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.CameraVideoOff: ImageVector
    get() {
        if (_CameraVideoOff != null) {
            return _CameraVideoOff!!
        }
        _CameraVideoOff = ImageVector.Builder(
            name = "CameraVideoOff",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.961f, 12.365f)
                arcToRelative(2f, 2f, 0f, false, false, 0.522f, -1.103f)
                lineToRelative(3.11f, 1.382f)
                arcTo(1f, 1f, 0f, false, false, 16f, 11.731f)
                verticalLineTo(4.269f)
                arcToRelative(1f, 1f, 0f, false, false, -1.406f, -0.913f)
                lineToRelative(-3.111f, 1.382f)
                arcTo(2f, 2f, 0f, false, false, 9.5f, 3f)
                horizontalLineTo(4.272f)
                close()
                moveToRelative(-10.114f, -9f)
                arcTo(2f, 2f, 0f, false, false, 0f, 5f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(5.728f)
                close()
                moveToRelative(9.746f, 11.925f)
                lineToRelative(-10f, -14f)
                lineToRelative(0.814f, -0.58f)
                lineToRelative(10f, 14f)
                close()
            }
        }.build()
        return _CameraVideoOff!!
    }

@Suppress("ObjectPropertyName")
private var _CameraVideoOff: ImageVector? = null
