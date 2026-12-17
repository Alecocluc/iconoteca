package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Scroll: ImageVector
    get() {
        if (_Scroll != null) {
            return _Scroll!!
        }
        _Scroll = ImageVector.Builder(
            name = "Scroll",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 92f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, true, 92f, 92f)
                close()
                moveToRelative(12f, 52f)
                horizontalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(132f, 48f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(88f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                curveToRelative(0f, 3.73f, 3.35f, 6.51f, 3.38f, 6.54f)
                lineToRelative(-0.18f, -0.14f)
                horizontalLineToRelative(0f)
                arcTo(12f, 12f, 0f, true, true, 16.81f, 89.59f)
                horizontalLineToRelative(0f)
                curveTo(15.49f, 88.62f, 4f, 79.55f, 4f, 64f)
                arcTo(36f, 36f, 0f, false, true, 40f, 28f)
                horizontalLineTo(176f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                verticalLineTo(164f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, 7.2f, 2.4f)
                curveTo(224.51f, 167.38f, 236f, 176.45f, 236f, 192f)
                close()
                moveTo(92.62f, 172.2f)
                arcTo(12f, 12f, 0f, false, true, 104f, 164f)
                horizontalLineToRelative(84f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(73.94f)
                arcTo(35.88f, 35.88f, 0f, false, true, 76f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                curveToRelative(0f, -3.58f, -3.17f, -6.38f, -3.2f, -6.4f)
                arcTo(12f, 12f, 0f, false, true, 92.62f, 172.2f)
                close()
                moveTo(212f, 192f)
                arcToRelative(7.69f, 7.69f, 0f, false, false, -1.24f, -4f)
                horizontalLineToRelative(-87f)
                arcToRelative(30.32f, 30.32f, 0f, false, true, 0.26f, 4f)
                arcToRelative(35.84f, 35.84f, 0f, false, true, -2.06f, 12f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, false, 212f, 192f)
                close()
            }
        }.build()
        return _Scroll!!
    }

@Suppress("ObjectPropertyName")
private var _Scroll: ImageVector? = null
