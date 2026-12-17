package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.IdentificationCard: ImageVector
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
                moveTo(198f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 198f, 112f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(38f, -82f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 56f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveTo(133.81f, 166.51f)
                arcToRelative(6f, 6f, 0f, false, true, -11.62f, 3f)
                curveTo(119.34f, 158.38f, 108.08f, 150f, 96f, 150f)
                reflectiveCurveToRelative(-23.33f, 8.38f, -26.19f, 19.5f)
                arcToRelative(6f, 6f, 0f, false, true, -11.62f, -3f)
                arcTo(38f, 38f, 0f, false, true, 76.78f, 143f)
                arcToRelative(30f, 30f, 0f, true, true, 38.45f, 0f)
                arcTo(38f, 38f, 0f, false, true, 133.81f, 166.51f)
                close()
                moveTo(96f, 138f)
                arcToRelative(18f, 18f, 0f, true, false, -18f, -18f)
                arcTo(18f, 18f, 0f, false, false, 96f, 138f)
                close()
            }
        }.build()
        return _IdentificationCard!!
    }

@Suppress("ObjectPropertyName")
private var _IdentificationCard: ImageVector? = null
