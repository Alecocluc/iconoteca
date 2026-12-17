package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserSwitch: ImageVector
    get() {
        if (_UserSwitch != null) {
            return _UserSwitch!!
        }
        _UserSwitch = ImageVector.Builder(
            name = "UserSwitch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(95.76f, 95.76f, 0f, false, true, -31.8f, 71.37f)
                arcTo(72f, 72f, 0f, false, false, 128f, 160f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(72f, 72f, 0f, false, false, -64.2f, 39.37f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, true, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253.66f, 133.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(216f, 132.69f)
                verticalLineTo(128f)
                arcTo(88f, 88f, 0f, false, false, 56.49f, 76.67f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, -9.34f)
                arcTo(104f, 104f, 0f, false, true, 232f, 128f)
                verticalLineToRelative(4.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(-41.18f, 55f)
                arcTo(104f, 104f, 0f, false, true, 24f, 128f)
                verticalLineToRelative(-4.69f)
                lineTo(13.66f, 133.66f)
                arcTo(8f, 8f, 0f, false, true, 2.34f, 122.34f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(40f, 123.31f)
                verticalLineTo(128f)
                arcToRelative(87.62f, 87.62f, 0f, false, false, 22.24f, 58.41f)
                arcTo(79.66f, 79.66f, 0f, false, true, 98.3f, 157.66f)
                arcToRelative(48f, 48f, 0f, true, true, 59.4f, 0f)
                arcToRelative(79.59f, 79.59f, 0f, false, true, 36.08f, 28.78f)
                arcToRelative(89.68f, 89.68f, 0f, false, false, 5.71f, -7.11f)
                arcToRelative(8f, 8f, 0f, false, true, 13f, 9.34f)
                close()
                moveTo(128f, 152f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 152f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(88.2f, 88.2f, 0f, false, false, 53.92f, -18.49f)
                arcToRelative(64f, 64f, 0f, false, false, -107.84f, 0f)
                arcTo(87.57f, 87.57f, 0f, false, false, 128f, 216f)
                close()
            }
        }.build()
        return _UserSwitch!!
    }

@Suppress("ObjectPropertyName")
private var _UserSwitch: ImageVector? = null
