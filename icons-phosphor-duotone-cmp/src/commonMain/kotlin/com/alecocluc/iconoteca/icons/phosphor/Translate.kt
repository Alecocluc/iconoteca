package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Translate: ImageVector
    get() {
        if (_Translate != null) {
            return _Translate!!
        }
        _Translate = ImageVector.Builder(
            name = "Translate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 184f)
                horizontalLineTo(136f)
                lineToRelative(40f, -80f)
                close()
                moveTo(88f, 127.56f)
                horizontalLineToRelative(0f)
                arcTo(95.78f, 95.78f, 0f, false, false, 120f, 56f)
                horizontalLineTo(56f)
                arcTo(95.78f, 95.78f, 0f, false, false, 88f, 127.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.15f, 212.42f)
                lineToRelative(-56f, -112f)
                arcToRelative(8f, 8f, 0f, false, false, -14.31f, 0f)
                lineToRelative(-21.71f, 43.43f)
                arcTo(88f, 88f, 0f, false, true, 100f, 126.93f)
                arcTo(103.65f, 103.65f, 0f, false, false, 127.69f, 64f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(96f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(87.63f)
                arcTo(87.7f, 87.7f, 0f, false, true, 88f, 116.35f)
                arcToRelative(87.74f, 87.74f, 0f, false, true, -19f, -31f)
                arcToRelative(8f, 8f, 0f, true, false, -15.08f, 5.34f)
                arcTo(103.63f, 103.63f, 0f, false, false, 76f, 127f)
                arcToRelative(87.55f, 87.55f, 0f, false, true, -52f, 17f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(103.46f, 103.46f, 0f, false, false, 64f, -22.08f)
                arcToRelative(104.18f, 104.18f, 0f, false, false, 51.44f, 21.31f)
                lineToRelative(-26.6f, 53.19f)
                arcToRelative(8f, 8f, 0f, false, false, 14.31f, 7.16f)
                lineTo(140.94f, 192f)
                horizontalLineToRelative(70.11f)
                lineToRelative(13.79f, 27.58f)
                arcTo(8f, 8f, 0f, false, false, 232f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.15f, -11.58f)
                close()
                moveTo(148.94f, 176f)
                lineTo(176f, 121.89f)
                lineTo(203.05f, 176f)
                close()
            }
        }.build()
        return _Translate!!
    }

@Suppress("ObjectPropertyName")
private var _Translate: ImageVector? = null
