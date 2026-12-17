package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ContentPasteSearch: ImageVector
    get() {
        if (_ContentPasteSearch != null) {
            return _ContentPasteSearch!!
        }
        _ContentPasteSearch = ImageVector.Builder(
            name = "ContentPasteSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                close()
                moveToRelative(7f, -2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.3f, 18.9f)
                curveToRelative(0.4f, -0.7f, 0.7f, -1.5f, 0.7f, -2.4f)
                curveToRelative(0f, -2.5f, -2f, -4.5f, -4.5f, -4.5f)
                reflectiveCurveTo(12f, 14f, 12f, 16.5f)
                reflectiveCurveToRelative(2f, 4.5f, 4.5f, 4.5f)
                curveToRelative(0.9f, 0f, 1.7f, -0.3f, 2.4f, -0.7f)
                lineToRelative(2.7f, 2.7f)
                lineToRelative(1.4f, -1.4f)
                lineToRelative(-2.7f, -2.7f)
                close()
                moveToRelative(-3.8f, 0.1f)
                curveToRelative(-1.4f, 0f, -2.5f, -1.1f, -2.5f, -2.5f)
                reflectiveCurveToRelative(1.1f, -2.5f, 2.5f, -2.5f)
                reflectiveCurveToRelative(2.5f, 1.1f, 2.5f, 2.5f)
                reflectiveCurveToRelative(-1.1f, 2.5f, -2.5f, 2.5f)
                close()
            }
        }.build()
        return _ContentPasteSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ContentPasteSearch: ImageVector? = null
