package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 68f)
                horizontalLineTo(190.06f)
                arcTo(33.82f, 33.82f, 0f, false, false, 196f, 49.69f)
                arcTo(36.62f, 36.62f, 0f, false, false, 158.31f, 12f)
                arcTo(33.44f, 33.44f, 0f, false, false, 134f, 23.25f)
                arcToRelative(54.65f, 54.65f, 0f, false, false, -6f, 8.3f)
                arcToRelative(54.65f, 54.65f, 0f, false, false, -6f, -8.3f)
                arcTo(33.44f, 33.44f, 0f, false, false, 97.69f, 12f)
                arcTo(36.62f, 36.62f, 0f, false, false, 60f, 49.69f)
                arcTo(33.82f, 33.82f, 0f, false, false, 65.94f, 68f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, false, 16f, 19.6f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(139.6f)
                arcTo(20f, 20f, 0f, false, false, 236f, 120f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveToRelative(-4f, 48f)
                horizontalLineTo(140f)
                verticalLineTo(92f)
                horizontalLineToRelative(72f)
                close()
                moveTo(152f, 39.17f)
                arcTo(9.59f, 9.59f, 0f, false, true, 159f, 36f)
                horizontalLineToRelative(0.35f)
                arcTo(12.62f, 12.62f, 0f, false, true, 172f, 49f)
                arcTo(9.59f, 9.59f, 0f, false, true, 168.83f, 56f)
                curveToRelative(-6.9f, 6.12f, -18.25f, 9.26f, -27.63f, 10.76f)
                curveTo(142.7f, 57.42f, 145.84f, 46.07f, 152f, 39.17f)
                close()
                moveTo(87.7f, 39.7f)
                arcTo(12.8f, 12.8f, 0f, false, true, 96.61f, 36f)
                horizontalLineTo(97f)
                arcTo(9.59f, 9.59f, 0f, false, true, 104f, 39.17f)
                curveToRelative(6.12f, 6.9f, 9.26f, 18.24f, 10.75f, 27.61f)
                curveTo(105.45f, 65.27f, 94f, 62.13f, 87.17f, 56f)
                arcTo(9.59f, 9.59f, 0f, false, true, 84f, 49f)
                arcTo(12.72f, 12.72f, 0f, false, true, 87.7f, 39.7f)
                close()
                moveTo(44f, 92f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(16f, 48f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(56f)
                horizontalLineTo(60f)
                close()
                moveToRelative(80f, 56f)
                verticalLineTo(140f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
