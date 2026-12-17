package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Trophy: ImageVector
    get() {
        if (_Trophy != null) {
            return _Trophy!!
        }
        _Trophy = ImageVector.Builder(
            name = "Trophy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 66f)
                horizontalLineTo(206f)
                verticalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 56f)
                verticalLineTo(66f)
                horizontalLineTo(24f)
                arcTo(14f, 14f, 0f, false, false, 10f, 80f)
                verticalLineTo(96f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, 38f)
                horizontalLineToRelative(5.14f)
                arcTo(78f, 78f, 0f, false, false, 122f, 189.75f)
                verticalLineTo(218f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(189.75f)
                curveToRelative(32.44f, -2.52f, 59.43f, -25.3f, 68.62f, -55.75f)
                horizontalLineTo(208f)
                arcToRelative(38f, 38f, 0f, false, false, 38f, -38f)
                verticalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 232f, 66f)
                close()
                moveTo(48f, 122f)
                arcTo(26f, 26f, 0f, false, true, 22f, 96f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(50f)
                verticalLineToRelative(34f)
                arcToRelative(80.87f, 80.87f, 0f, false, false, 0.65f, 10f)
                close()
                moveToRelative(80.5f, 56f)
                arcTo(66f, 66f, 0f, false, true, 62f, 112f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(55.1f)
                curveTo(194f, 147.72f, 164.62f, 177.73f, 128.5f, 178f)
                close()
                moveTo(234f, 96f)
                arcToRelative(26f, 26f, 0f, false, true, -26f, 26f)
                horizontalLineToRelative(-2.77f)
                arcToRelative(78.45f, 78.45f, 0f, false, false, 0.77f, -10.9f)
                verticalLineTo(78f)
                horizontalLineToRelative(26f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _Trophy!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy: ImageVector? = null
