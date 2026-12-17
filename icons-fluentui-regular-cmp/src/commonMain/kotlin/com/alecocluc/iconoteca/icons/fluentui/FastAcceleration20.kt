package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FastAcceleration20: ImageVector
    get() {
        if (_FastAcceleration20 != null) {
            return _FastAcceleration20!!
        }
        _FastAcceleration20 = ImageVector.Builder(
            name = "FastAcceleration20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 4f)
                arcToRelative(6f, 6f, 0f, true, true, -3.3f, 11.01f)
                verticalLineTo(15f)
                horizontalLineToRelative(-0.02f)
                arcTo(6f, 6f, 0f, false, true, 11f, 4f)
                close()
                moveTo(5.25f, 14f)
                curveToRelative(0.26f, 0.36f, 0.54f, 0.7f, 0.85f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.9f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -12f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.6f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, -1.43f, 8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.75f)
                close()
                moveTo(8.2f, 7.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, 0f, 4.2f)
                lineToRelative(1.08f, -1.08f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.04f)
                lineTo(8.2f, 7.9f)
                close()
                moveToRelative(0.7f, -0.7f)
                lineToRelative(1.08f, 1.08f)
                arcToRelative(2f, 2f, 0f, false, true, 2.04f, 0f)
                lineTo(13.1f, 7.2f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -4.2f, 0f)
                close()
                moveToRelative(4.9f, 0.7f)
                lineToRelative(-1.08f, 1.08f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.04f)
                lineToRelative(1.08f, 1.08f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, 0f, -4.2f)
                close()
                moveToRelative(-0.7f, 4.9f)
                lineToRelative(-1.08f, -1.08f)
                arcToRelative(2f, 2f, 0f, false, true, -2.04f, 0f)
                lineTo(8.9f, 12.8f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, 4.2f, 0f)
                close()
                moveTo(6.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
            }
        }.build()
        return _FastAcceleration20!!
    }

@Suppress("ObjectPropertyName")
private var _FastAcceleration20: ImageVector? = null
