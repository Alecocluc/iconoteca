package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MegaphoneSimple: ImageVector
    get() {
        if (_MegaphoneSimple != null) {
            return _MegaphoneSimple!!
        }
        _MegaphoneSimple = ImageVector.Builder(
            name = "MegaphoneSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 88.59f)
                lineToRelative(-176.08f, -54f)
                arcTo(14f, 14f, 0f, false, false, 26f, 48f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                arcToRelative(14.59f, 14.59f, 0f, false, false, 4f, -0.59f)
                lineTo(130f, 179f)
                verticalLineToRelative(13f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(32f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(160.62f)
                lineToRelative(30f, -9.19f)
                arcTo(14.07f, 14.07f, 0f, false, false, 230f, 138f)
                verticalLineTo(102f)
                arcTo(14f, 14f, 0f, false, false, 220f, 88.59f)
                close()
                moveTo(40.56f, 193.92f)
                arcToRelative(2f, 2f, 0f, false, true, -1.76f, -0.32f)
                arcTo(2f, 2f, 0f, false, true, 38f, 192f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 0.8f, -1.6f)
                arcTo(2.05f, 2.05f, 0f, false, true, 40f, 46f)
                arcToRelative(1.79f, 1.79f, 0f, false, true, 0.49f, 0.08f)
                lineTo(130f, 73.53f)
                verticalLineToRelative(92.95f)
                close()
                moveTo(178f, 192f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(144f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(175.35f)
                lineToRelative(36f, -11f)
                close()
                moveToRelative(40f, -54f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 1.92f)
                lineToRelative(-0.08f, 0f)
                lineTo(142f, 162.8f)
                verticalLineTo(77.21f)
                lineToRelative(74.56f, 22.87f)
                arcTo(2f, 2f, 0f, false, true, 218f, 102f)
                close()
            }
        }.build()
        return _MegaphoneSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneSimple: ImageVector? = null
