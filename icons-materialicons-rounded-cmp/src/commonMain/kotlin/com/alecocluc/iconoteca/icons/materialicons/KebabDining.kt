package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KebabDining: ImageVector
    get() {
        if (_KebabDining != null) {
            return _KebabDining!!
        }
        _KebabDining = ImageVector.Builder(
            name = "KebabDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 13f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineTo(19f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2.25f)
                verticalLineTo(7f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(1f)
                horizontalLineTo(10f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(7.75f)
                close()
                moveToRelative(10f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-1f)
                horizontalLineTo(14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-0.75f)
                verticalLineToRelative(1f)
                horizontalLineTo(20f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-2.25f)
                close()
            }
        }.build()
        return _KebabDining!!
    }

@Suppress("ObjectPropertyName")
private var _KebabDining: ImageVector? = null
