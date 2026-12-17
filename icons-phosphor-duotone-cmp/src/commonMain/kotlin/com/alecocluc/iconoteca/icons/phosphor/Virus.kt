package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Virus: ImageVector
    get() {
        if (_Virus != null) {
            return _Virus!!
        }
        _Virus = ImageVector.Builder(
            name = "Virus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 40f)
                arcToRelative(88f, 88f, 0f, true, false, 88f, 88f)
                arcTo(88f, 88f, 0f, false, false, 128f, 40f)
                close()
                moveToRelative(-20f, 88f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 108f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 136f, 108f)
                close()
                moveToRelative(-28f, 12f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 108f, 120f)
                close()
                moveToRelative(68f, -8f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 112f)
                close()
                moveToRelative(-32f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 176f)
                close()
                moveToRelative(96f, -56f)
                horizontalLineTo(223.66f)
                arcToRelative(95.52f, 95.52f, 0f, false, false, -22.39f, -53.95f)
                lineToRelative(12.39f, -12.39f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(190f, 54.73f)
                arcTo(95.52f, 95.52f, 0f, false, false, 136f, 32.34f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(32.34f)
                arcTo(95.52f, 95.52f, 0f, false, false, 66.05f, 54.73f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(54.73f, 66.05f)
                arcToRelative(95.52f, 95.52f, 0f, false, false, -22.39f, 54f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(32.34f)
                arcTo(95.52f, 95.52f, 0f, false, false, 54.73f, 190f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(12.39f, -12.39f)
                arcToRelative(95.52f, 95.52f, 0f, false, false, 54f, 22.39f)
                verticalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(223.66f)
                arcTo(95.52f, 95.52f, 0f, false, false, 190f, 201.27f)
                lineToRelative(12.39f, 12.39f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(201.27f, 190f)
                arcTo(95.52f, 95.52f, 0f, false, false, 223.66f, 136f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(128f, 208f)
                arcToRelative(80f, 80f, 0f, true, true, 80f, -80f)
                arcTo(80.09f, 80.09f, 0f, false, true, 128f, 208f)
                close()
            }
        }.build()
        return _Virus!!
    }

@Suppress("ObjectPropertyName")
private var _Virus: ImageVector? = null
