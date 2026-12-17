package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 48f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 48.6f, -43f, 88f, -96f, 88f)
                reflectiveCurveToRelative(-96f, -39.4f, -96f, -88f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(67.6f, 67.6f)
                horizontalLineToRelative(0f)
                arcToRelative(102.87f, 102.87f, 0f, false, true, 120.8f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(21.94f, -25.24f)
                arcTo(8f, 8f, 0f, false, true, 224f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 96f, 140f)
                close()
                moveToRelative(76f, -12f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 172f, 128f)
                close()
                moveToRelative(60f, -80f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 52.93f, -46.65f, 96f, -104f, 96f)
                reflectiveCurveTo(24f, 188.93f, 24f, 136f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 51.31f, 36.69f)
                curveToRelative(0.14f, 0.14f, 0.26f, 0.27f, 0.38f, 0.41f)
                lineTo(69f, 57f)
                arcToRelative(111.22f, 111.22f, 0f, false, true, 118.1f, 0f)
                lineTo(204.31f, 37.1f)
                curveToRelative(0.12f, -0.14f, 0.24f, -0.27f, 0.38f, -0.41f)
                arcTo(16f, 16f, 0f, false, true, 232f, 48f)
                close()
                moveToRelative(-16f, 0f)
                lineToRelative(-21.56f, 24.8f)
                arcTo(8f, 8f, 0f, false, true, 183.63f, 74f)
                arcTo(88.86f, 88.86f, 0f, false, false, 168f, 64.75f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(59.05f)
                arcToRelative(97.43f, 97.43f, 0f, false, false, -16f, -2.72f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(56.33f)
                arcToRelative(97.43f, 97.43f, 0f, false, false, -16f, 2.72f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                verticalLineTo(64.75f)
                arcTo(88.86f, 88.86f, 0f, false, false, 72.37f, 74f)
                arcToRelative(8f, 8f, 0f, false, true, -10.81f, -1.17f)
                lineTo(40f, 48f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 41.66f, 35.21f, 76f, 80f, 79.67f)
                verticalLineTo(195.31f)
                lineToRelative(-13.66f, -13.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.31f)
                lineTo(128f, 180.68f)
                lineToRelative(10.34f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.31f)
                lineTo(136f, 195.31f)
                verticalLineToRelative(20.36f)
                curveToRelative(44.79f, -3.69f, 80f, -38f, 80f, -79.67f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
