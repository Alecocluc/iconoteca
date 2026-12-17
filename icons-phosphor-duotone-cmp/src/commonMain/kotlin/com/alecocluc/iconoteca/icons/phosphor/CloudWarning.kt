package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudWarning: ImageVector
    get() {
        if (_CloudWarning != null) {
            return _CloudWarning!!
        }
        _CloudWarning = ImageVector.Builder(
            name = "CloudWarning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 127.62f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                horizontalLineTo(72f)
                arcTo(56f, 56f, 0f, true, true, 85.92f, 97.36f)
                lineToRelative(0f, 0.1f)
                arcTo(80f, 80f, 0f, false, true, 240f, 127.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 40f)
                arcTo(88.09f, 88.09f, 0f, false, false, 81.29f, 88.67f)
                arcTo(64f, 64f, 0f, true, false, 72f, 216f)
                horizontalLineToRelative(88f)
                arcToRelative(88f, 88f, 0f, false, false, 0f, -176f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(72f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, -96f)
                curveToRelative(1.1f, 0f, 2.2f, 0f, 3.29f, 0.11f)
                arcTo(88f, 88f, 0f, false, false, 72f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(72f, 72f, 0f, true, true, 72f, 72f)
                close()
                moveToRelative(-8f, -72f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(20f, 36f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 164f)
                close()
            }
        }.build()
        return _CloudWarning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWarning: ImageVector? = null
