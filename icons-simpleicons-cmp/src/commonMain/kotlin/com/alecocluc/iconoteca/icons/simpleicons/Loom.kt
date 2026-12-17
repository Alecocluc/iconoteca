package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Loom: ImageVector
    get() {
        if (_Loom != null) {
            return _Loom!!
        }
        _Loom = ImageVector.Builder(
            name = "Loom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.665f)
                horizontalLineToRelative(-7.018f)
                lineToRelative(6.078f, -3.509f)
                lineToRelative(-1.335f, -2.312f)
                lineToRelative(-6.078f, 3.509f)
                lineToRelative(3.508f, -6.077f)
                lineTo(16.843f, 0.94f)
                lineToRelative(-3.508f, 6.077f)
                verticalLineTo(0f)
                horizontalLineToRelative(-2.67f)
                verticalLineToRelative(7.018f)
                lineTo(7.156f, 0.94f)
                lineTo(4.844f, 2.275f)
                lineToRelative(3.509f, 6.077f)
                lineToRelative(-6.078f, -3.508f)
                lineTo(0.94f, 7.156f)
                lineToRelative(6.078f, 3.509f)
                horizontalLineTo(0f)
                verticalLineToRelative(2.67f)
                horizontalLineToRelative(7.017f)
                lineTo(0.94f, 16.844f)
                lineToRelative(1.335f, 2.313f)
                lineToRelative(6.077f, -3.508f)
                lineToRelative(-3.509f, 6.077f)
                lineToRelative(2.312f, 1.335f)
                lineToRelative(3.509f, -6.078f)
                verticalLineTo(24f)
                horizontalLineToRelative(2.67f)
                verticalLineToRelative(-7.017f)
                lineToRelative(3.508f, 6.077f)
                lineToRelative(2.312f, -1.335f)
                lineToRelative(-3.509f, -6.078f)
                lineToRelative(6.078f, 3.509f)
                lineToRelative(1.335f, -2.313f)
                lineToRelative(-6.077f, -3.508f)
                horizontalLineToRelative(7.017f)
                verticalLineToRelative(-2.67f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-12f, 4.966f)
                arcToRelative(3.645f, 3.645f, 0f, true, true, 0f, -7.29f)
                arcToRelative(3.645f, 3.645f, 0f, false, true, 0f, 7.29f)
                close()
            }
        }.build()
        return _Loom!!
    }

@Suppress("ObjectPropertyName")
private var _Loom: ImageVector? = null
