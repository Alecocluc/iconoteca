package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.IdentificationCard: ImageVector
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
                moveTo(196f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 196f, 112f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(36f, -84f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
                moveTo(131.87f, 167f)
                arcToRelative(4f, 4f, 0f, true, true, -7.74f, 2f)
                curveTo(121.06f, 157f, 109f, 148f, 96f, 148f)
                reflectiveCurveToRelative(-25f, 9f, -28.13f, 21f)
                arcTo(4f, 4f, 0f, false, true, 64f, 172f)
                arcToRelative(3.87f, 3.87f, 0f, false, true, -1f, -0.13f)
                arcTo(4f, 4f, 0f, false, true, 60.13f, 167f)
                arcToRelative(36.28f, 36.28f, 0f, false, true, 20.43f, -23.66f)
                arcToRelative(28f, 28f, 0f, true, true, 30.88f, 0f)
                arcTo(36.2f, 36.2f, 0f, false, true, 131.87f, 167f)
                close()
                moveTo(96f, 140f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 96f, 140f)
                close()
            }
        }.build()
        return _IdentificationCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationCard: ImageVector? = null
