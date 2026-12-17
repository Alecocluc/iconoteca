package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SimCard: ImageVector
    get() {
        if (_SimCard != null) {
            return _SimCard!!
        }
        _SimCard = ImageVector.Builder(
            name = "SimCard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 120f)
                verticalLineToRelative(72f)
                horizontalLineTo(80f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(200f, 216f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                horizontalLineToRelative(92.69f)
                lineTo(200f, 91.31f)
                verticalLineTo(216f)
                close()
                moveTo(176f, 112f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 176f, 112f)
                close()
                moveToRelative(-8f, 72f)
                horizontalLineTo(152f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(120f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(88f)
                verticalLineTo(128f)
                horizontalLineToRelative(80f)
                close()
            }
        }.build()
        return _SimCard!!
    }

@Suppress("ObjectPropertyName")
private var _SimCard: ImageVector? = null
