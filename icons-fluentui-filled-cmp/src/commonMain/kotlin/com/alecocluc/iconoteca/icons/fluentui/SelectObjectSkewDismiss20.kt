package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectObjectSkewDismiss20: ImageVector
    get() {
        if (_SelectObjectSkewDismiss20 != null) {
            return _SelectObjectSkewDismiss20!!
        }
        _SelectObjectSkewDismiss20 = ImageVector.Builder(
            name = "SelectObjectSkewDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(-13f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(4f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(3.89f, 0.75f)
                horizontalLineToRelative(4.22f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(9.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(3.6f, 13f)
                lineTo(5.98f, 6.5f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                lineToRelative(-2.37f, 6.52f)
                curveToRelative(-0.4f, -0.3f, -0.88f, -0.48f, -1.41f, -0.5f)
                close()
                moveToRelative(2.28f, 3.25f)
                horizontalLineToRelative(3.4f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.28f, -1.5f)
                horizontalLineTo(5.89f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(16.39f, 7f)
                lineToRelative(-0.77f, 2.11f)
                arcToRelative(5.52f, 5.52f, 0f, false, false, -1.56f, -0.1f)
                lineToRelative(0.92f, -2.52f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _SelectObjectSkewDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkewDismiss20: ImageVector? = null
