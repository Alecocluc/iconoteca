package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.IdentificationCard: ImageVector
    get() {
        if (_IdentificationCard != null) {
            return _IdentificationCard!!
        }
        _IdentificationCard = ImageVector.Builder(
            name = "IdentificationCard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 120f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 112f, 120f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(135.75f, 166f)
                arcToRelative(39.76f, 39.76f, 0f, false, false, -17.19f, -23.34f)
                arcToRelative(32f, 32f, 0f, true, false, -45.12f, 0f)
                arcTo(39.84f, 39.84f, 0f, false, false, 56.25f, 166f)
                arcToRelative(8f, 8f, 0f, false, false, 15.5f, 4f)
                curveToRelative(2.64f, -10.25f, 13.06f, -18f, 24.25f, -18f)
                reflectiveCurveToRelative(21.62f, 7.73f, 24.25f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 15.5f, -4f)
                close()
                moveTo(200f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, false, 200f, 144f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, false, 200f, 112f)
                close()
            }
        }.build()
        return _IdentificationCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationCard: ImageVector? = null
