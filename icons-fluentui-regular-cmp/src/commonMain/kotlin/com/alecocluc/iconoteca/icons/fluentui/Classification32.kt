package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Classification32: ImageVector
    get() {
        if (_Classification32 != null) {
            return _Classification32!!
        }
        _Classification32 = ImageVector.Builder(
            name = "Classification32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.21f, 2f)
                arcToRelative(4.79f, 4.79f, 0f, false, true, 2.35f, 8.96f)
                lineToRelative(-4.99f, 2.8f)
                lineToRelative(3.12f, 3.12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                lineToRelative(-4.1f, 4.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.13f, 0f)
                lineToRelative(-0.73f, -0.72f)
                lineToRelative(-2.42f, 2.43f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineToRelative(-8.76f, -8.76f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(2.43f, -2.43f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(4.1f, -4.1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.37f, 0f)
                lineToRelative(3.1f, 3.1f)
                lineToRelative(2.81f, -4.98f)
                arcTo(4.79f, 4.79f, 0f, false, true, 25.21f, 2f)
                close()
                moveTo(4.37f, 17.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.77f)
                lineToRelative(8.75f, 8.76f)
                curveToRelative(0.5f, 0.49f, 1.28f, 0.49f, 1.77f, 0f)
                lineToRelative(2.43f, -2.43f)
                lineTo(6.8f, 14.68f)
                lineTo(4.37f, 17.1f)
                close()
                moveToRelative(9.35f, -9.37f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-3.75f, 3.75f)
                lineToRelative(14.1f, 14.1f)
                lineToRelative(3.74f, -3.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineTo(13.72f, 7.73f)
                close()
                moveTo(25.22f, 4f)
                curveToRelative(-1.01f, 0f, -1.94f, 0.54f, -2.43f, 1.42f)
                lineToRelative(-3.08f, 5.47f)
                lineToRelative(1.4f, 1.4f)
                lineToRelative(5.47f, -3.08f)
                arcTo(2.79f, 2.79f, 0f, false, false, 25.21f, 4f)
                close()
            }
        }.build()
        return _Classification32!!
    }

@Suppress("ObjectPropertyName")
private var _Classification32: ImageVector? = null
