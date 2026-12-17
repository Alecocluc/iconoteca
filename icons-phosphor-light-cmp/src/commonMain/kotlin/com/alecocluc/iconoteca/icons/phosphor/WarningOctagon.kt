package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WarningOctagon: ImageVector
    get() {
        if (_WarningOctagon != null) {
            return _WarningOctagon!!
        }
        _WarningOctagon = ImageVector.Builder(
            name = "WarningOctagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 136f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveTo(230f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, -4.1f, 9.9f)
                lineTo(174.35f, 225.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, -9.9f, 4.1f)
                horizontalLineTo(91.55f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, -9.9f, -4.1f)
                lineTo(30.1f, 174.35f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, -4.1f, -9.9f)
                verticalLineTo(91.55f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, 4.1f, -9.9f)
                lineTo(81.65f, 30.1f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, 9.9f, -4.1f)
                horizontalLineToRelative(72.9f)
                arcToRelative(13.92f, 13.92f, 0f, false, true, 9.9f, 4.1f)
                lineTo(225.9f, 81.65f)
                arcTo(13.92f, 13.92f, 0f, false, true, 230f, 91.55f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(165.87f, 38.59f)
                arcToRelative(2f, 2f, 0f, false, false, -1.42f, -0.59f)
                horizontalLineTo(91.55f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, 0.59f)
                lineTo(38.58f, 90.13f)
                arcTo(2f, 2f, 0f, false, false, 38f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(2f, 2f, 0f, false, false, 0.59f, 1.42f)
                lineToRelative(51.54f, 51.54f)
                arcToRelative(2f, 2f, 0f, false, false, 1.42f, 0.59f)
                horizontalLineToRelative(72.9f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, -0.59f)
                lineToRelative(51.56f, -51.54f)
                arcToRelative(2f, 2f, 0f, false, false, 0.58f, -1.42f)
                close()
                moveTo(128f, 162f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 128f, 162f)
                close()
            }
        }.build()
        return _WarningOctagon!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOctagon: ImageVector? = null
