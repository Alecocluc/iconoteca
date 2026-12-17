package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AutofpsSelect: ImageVector
    get() {
        if (_AutofpsSelect != null) {
            return _AutofpsSelect!!
        }
        _AutofpsSelect = ImageVector.Builder(
            name = "AutofpsSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.03f, 6.3f)
                horizontalLineToRelative(-0.06f)
                lineToRelative(-1.02f, 2.89f)
                horizontalLineToRelative(2.1f)
                close()
                moveTo(4f, 22f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 15f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                reflectiveCurveToRelative(-6f, 2.69f, -6f, 6f)
                reflectiveCurveToRelative(2.69f, 6f, 6f, 6f)
                close()
                moveToRelative(0f, -10f)
                curveToRelative(0.38f, 0f, 0.71f, 0.23f, 0.85f, 0.59f)
                lineToRelative(2.12f, 5.65f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, -0.53f, 0.76f)
                curveToRelative(-0.24f, 0f, -0.45f, -0.15f, -0.53f, -0.38f)
                lineToRelative(-0.49f, -1.41f)
                horizontalLineToRelative(-2.83f)
                lineToRelative(-0.5f, 1.41f)
                arcToRelative(0.564f, 0.564f, 0f, true, true, -1.06f, -0.38f)
                lineToRelative(2.12f, -5.65f)
                curveToRelative(0.14f, -0.36f, 0.47f, -0.59f, 0.85f, -0.59f)
                close()
                moveTo(8f, 22f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(3f, -4f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
            }
        }.build()
        return _AutofpsSelect!!
    }

@Suppress("ObjectPropertyName")
private var _AutofpsSelect: ImageVector? = null
