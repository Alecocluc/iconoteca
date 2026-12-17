package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Classification32: ImageVector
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
                moveTo(25.13f, 2f)
                arcToRelative(4.87f, 4.87f, 0f, false, true, 2.28f, 9.17f)
                lineToRelative(-4.86f, 2.57f)
                lineToRelative(3.14f, 3.14f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                lineToRelative(-4.07f, 4.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineToRelative(-0.74f, -0.73f)
                lineToRelative(-2.47f, 2.47f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineTo(2.96f, 20.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(2.47f, -2.46f)
                lineToRelative(-0.73f, -0.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(4.08f, -4.07f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(3.13f, 3.12f)
                lineToRelative(2.57f, -4.85f)
                curveTo(21.67f, 3f, 23.33f, 2f, 25.13f, 2f)
                close()
                moveTo(3.66f, 16.42f)
                curveToRelative(-0.88f, 0.87f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(8.75f, 8.74f)
                curveToRelative(0.87f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(2.47f, -2.47f)
                lineTo(6.13f, 13.95f)
                lineToRelative(-2.47f, 2.47f)
                close()
                moveToRelative(10.76f, -9.4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.95f, 0f)
                lineTo(5.4f, 11.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(14.8f, 14.8f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                lineToRelative(4.07f, -4.07f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                lineTo(14.42f, 7.02f)
                close()
                moveTo(25.12f, 3f)
                curveToRelative(-1.42f, 0f, -2.74f, 0.8f, -3.41f, 2.06f)
                lineTo(19f, 10.18f)
                lineTo(21.8f, 13f)
                lineToRelative(5.13f, -2.71f)
                arcTo(3.87f, 3.87f, 0f, false, false, 25.13f, 3f)
                close()
            }
        }.build()
        return _Classification32!!
    }

@Suppress("ObjectPropertyName")
private var _Classification32: ImageVector? = null
