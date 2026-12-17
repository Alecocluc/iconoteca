package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CloudSync: ImageVector
    get() {
        if (_CloudSync != null) {
            return _CloudSync!!
        }
        _CloudSync = ImageVector.Builder(
            name = "CloudSync",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(21.51f, 18f)
                horizontalLineTo(15f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                reflectiveCurveToRelative(1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveToRelative(-0.01f, 0.27f, -0.23f, 0.5f, -0.5f, 0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 14.98f)
                curveToRelative(-0.02f, 0f, -0.03f, 0f, -0.05f, 0.01f)
                arcTo(3.49f, 3.49f, 0f, false, false, 18f, 12f)
                curveToRelative(-1.4f, 0f, -2.6f, 0.83f, -3.16f, 2.02f)
                arcTo(2.988f, 2.988f, 0f, false, false, 12f, 17f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                lineToRelative(6.5f, -0.02f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(0.01f, 3.02f)
                horizontalLineTo(15f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1.25f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                reflectiveCurveToRelative(1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveToRelative(-0.01f, 0.27f, -0.23f, 0.5f, -0.5f, 0.5f)
                close()
                moveTo(10f, 4.26f)
                verticalLineToRelative(2.09f)
                curveTo(7.67f, 7.18f, 6f, 9.39f, 6f, 12f)
                curveToRelative(0f, 1.77f, 0.78f, 3.34f, 2f, 4.44f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.73f)
                arcTo(7.942f, 7.942f, 0f, false, true, 4f, 12f)
                curveToRelative(0f, -3.73f, 2.55f, -6.85f, 6f, -7.74f)
                close()
                moveTo(20f, 6f)
                horizontalLineToRelative(-2.73f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, 2.66f, 5f)
                horizontalLineToRelative(-2.02f)
                curveToRelative(-0.23f, -1.36f, -0.93f, -2.55f, -1.91f, -3.44f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _CloudSync!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSync: ImageVector? = null
