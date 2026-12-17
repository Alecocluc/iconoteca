package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.17f, 141.71f)
                lineTo(196f, 121.21f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 190f, 93.58f)
                lineTo(140f, 65f)
                verticalLineTo(52f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(28f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineTo(65f)
                lineTo(66.05f, 93.58f)
                arcTo(12f, 12f, 0f, false, false, 60f, 104f)
                verticalLineToRelative(17.21f)
                lineToRelative(-34.17f, 20.5f)
                arcTo(12f, 12f, 0f, false, false, 20f, 152f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(172f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(76f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 230.17f, 141.71f)
                close()
                moveTo(44f, 158.79f)
                lineToRelative(16f, -9.6f)
                verticalLineTo(204f)
                horizontalLineTo(44f)
                close()
                moveTo(128f, 140f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(32f)
                horizontalLineTo(84f)
                verticalLineTo(111f)
                lineToRelative(44f, -25.14f)
                lineTo(172f, 111f)
                verticalLineToRelative(93f)
                horizontalLineTo(160f)
                verticalLineTo(172f)
                arcTo(32f, 32f, 0f, false, false, 128f, 140f)
                close()
                moveToRelative(84f, 64f)
                horizontalLineTo(196f)
                verticalLineTo(149.19f)
                lineToRelative(16f, 9.6f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
