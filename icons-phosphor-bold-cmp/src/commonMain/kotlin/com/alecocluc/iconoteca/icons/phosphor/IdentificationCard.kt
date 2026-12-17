package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.IdentificationCard: ImageVector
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
                moveTo(144f, 108f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(156f)
                arcTo(12f, 12f, 0f, false, true, 144f, 108f)
                close()
                moveToRelative(12f, 52f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(44f)
                verticalLineTo(196f)
                horizontalLineTo(212f)
                close()
                moveTo(54.28f, 159.37f)
                arcTo(43.82f, 43.82f, 0f, false, true, 67.53f, 142f)
                arcToRelative(36f, 36f, 0f, true, true, 56.94f, 0f)
                arcToRelative(43.84f, 43.84f, 0f, false, true, 13.26f, 17.37f)
                arcToRelative(12f, 12f, 0f, false, true, -22.15f, 9.26f)
                curveTo(112.48f, 161.19f, 104.42f, 156f, 96f, 156f)
                reflectiveCurveToRelative(-16.47f, 5.2f, -19.59f, 12.63f)
                arcToRelative(12f, 12f, 0f, true, true, -22.13f, -9.26f)
                close()
                moveTo(84f, 120f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 84f, 120f)
                close()
            }
        }.build()
        return _IdentificationCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationCard: ImageVector? = null
