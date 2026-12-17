package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterTiltShift: ImageVector
    get() {
        if (_FilterTiltShift != null) {
            return _FilterTiltShift!!
        }
        _FilterTiltShift = ImageVector.Builder(
            name = "FilterTiltShift",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2.05f)
                verticalLineToRelative(2.02f)
                curveToRelative(1.46f, 0.18f, 2.79f, 0.76f, 3.9f, 1.62f)
                lineToRelative(1.42f, -1.43f)
                arcTo(9.949f, 9.949f, 0f, false, false, 13f, 2.05f)
                close()
                moveToRelative(0f, 17.88f)
                verticalLineToRelative(2.02f)
                curveToRelative(2.01f, -0.2f, 3.84f, -1f, 5.32f, -2.21f)
                lineToRelative(-1.43f, -1.43f)
                curveToRelative(-1.1f, 0.86f, -2.43f, 1.44f, -3.89f, 1.62f)
                close()
                moveToRelative(-8.74f, -1.61f)
                lineToRelative(1.43f, -1.43f)
                arcTo(7.868f, 7.868f, 0f, false, true, 4.07f, 13f)
                horizontalLineTo(2.05f)
                curveToRelative(0.2f, 2.01f, 1f, 3.84f, 2.21f, 5.32f)
                close()
                moveTo(2.05f, 11f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.18f, -1.46f, 0.76f, -2.79f, 1.62f, -3.9f)
                lineTo(4.26f, 5.68f)
                arcTo(9.949f, 9.949f, 0f, false, false, 2.05f, 11f)
                close()
                moveToRelative(16.26f, -3.9f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, 1.62f, 3.9f)
                horizontalLineToRelative(2.02f)
                curveToRelative(-0.2f, -2.01f, -1f, -3.84f, -2.21f, -5.32f)
                lineTo(18.31f, 7.1f)
                close()
                moveTo(7.1f, 5.69f)
                arcTo(7.941f, 7.941f, 0f, false, true, 11f, 4.07f)
                verticalLineTo(2.05f)
                curveToRelative(-2.01f, 0.2f, -3.84f, 1f, -5.32f, 2.21f)
                lineTo(7.1f, 5.69f)
                close()
                moveTo(5.68f, 19.74f)
                arcTo(9.981f, 9.981f, 0f, false, false, 11f, 21.95f)
                verticalLineToRelative(-2.02f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, -3.9f, -1.62f)
                lineToRelative(-1.42f, 1.43f)
                close()
                moveToRelative(16.27f, -6.73f)
                horizontalLineToRelative(-2.02f)
                arcToRelative(7.945f, 7.945f, 0f, false, true, -1.62f, 3.89f)
                lineToRelative(1.43f, 1.43f)
                arcToRelative(9.981f, 9.981f, 0f, false, false, 2.21f, -5.32f)
                close()
                moveTo(9f, 12f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                close()
            }
        }.build()
        return _FilterTiltShift!!
    }

@Suppress("ObjectPropertyName")
private var _FilterTiltShift: ImageVector? = null
