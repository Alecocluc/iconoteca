package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.IdentificationCard: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveTo(96f, 144f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 96f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 200f, 112f)
                close()
                moveToRelative(-8f, 24f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(40f, -80f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(216f, 200f)
                verticalLineTo(56f)
                horizontalLineTo(40f)
                verticalLineTo(200f)
                horizontalLineTo(216f)
                close()
                moveToRelative(-80.26f, -34f)
                arcToRelative(8f, 8f, 0f, true, true, -15.5f, 4f)
                curveToRelative(-2.63f, -10.26f, -13.06f, -18f, -24.25f, -18f)
                reflectiveCurveToRelative(-21.61f, 7.74f, -24.25f, 18f)
                arcToRelative(8f, 8f, 0f, true, true, -15.5f, -4f)
                arcToRelative(39.84f, 39.84f, 0f, false, true, 17.19f, -23.34f)
                arcToRelative(32f, 32f, 0f, true, true, 45.12f, 0f)
                arcTo(39.76f, 39.76f, 0f, false, true, 135.75f, 166f)
                close()
                moveTo(96f, 136f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 96f, 136f)
                close()
            }
        }.build()
        return _IdentificationCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationCard: ImageVector? = null
