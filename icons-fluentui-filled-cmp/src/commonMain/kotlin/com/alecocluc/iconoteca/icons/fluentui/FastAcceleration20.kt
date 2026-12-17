package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FastAcceleration20: ImageVector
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
                moveTo(8.9f, 7.2f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 4.2f, 0f)
                lineToRelative(-1.08f, 1.08f)
                arcToRelative(2f, 2f, 0f, false, false, -2.04f, 0f)
                lineTo(8.9f, 7.2f)
                close()
                moveTo(13f, 10f)
                arcToRelative(2f, 2f, 0f, false, false, -0.28f, -1.02f)
                lineTo(13.8f, 7.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 0f, 4.2f)
                lineToRelative(-1.08f, -1.08f)
                arcTo(2f, 2f, 0f, false, false, 13f, 10f)
                close()
                moveToRelative(-2f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, 1.02f, -0.28f)
                lineToRelative(1.08f, 1.08f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -4.2f, 0f)
                lineToRelative(1.08f, -1.08f)
                arcTo(2f, 2f, 0f, false, false, 11f, 12f)
                close()
                moveToRelative(-2f, -2f)
                curveToRelative(0f, 0.37f, 0.1f, 0.72f, 0.28f, 1.02f)
                lineTo(8.2f, 12.1f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 0f, -4.2f)
                lineToRelative(1.08f, 1.08f)
                arcTo(2f, 2f, 0f, false, false, 9f, 10f)
                close()
                moveTo(6.1f, 5f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, -1.43f, 8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.26f, 0.36f, 0.54f, 0.7f, 0.85f, 1f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5.9f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -12f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.6f)
                close()
                moveTo(11f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _FastAcceleration20!!
    }

@Suppress("ObjectPropertyName")
private var _FastAcceleration20: ImageVector? = null
