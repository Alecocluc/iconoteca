package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookTheta24: ImageVector
    get() {
        if (_BookTheta24 != null) {
            return _BookTheta24!!
        }
        _BookTheta24 = ImageVector.Builder(
            name = "BookTheta24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.12f, 14f)
                curveToRelative(0.37f, -0.5f, 0.66f, -1.2f, 0.8f, -2f)
                horizontalLineToRelative(-4.84f)
                curveToRelative(0.14f, 0.8f, 0.43f, 1.5f, 0.8f, 2f)
                curveToRelative(0.52f, 0.72f, 1.11f, 1f, 1.62f, 1f)
                curveToRelative(0.5f, 0f, 1.1f, -0.28f, 1.62f, -1f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(0.44f, 0.6f, 0.78f, 1.48f, 0.86f, 2.5f)
                horizontalLineToRelative(-4.96f)
                curveToRelative(0.08f, -1.02f, 0.42f, -1.9f, 0.86f, -2.5f)
                curveToRelative(0.52f, -0.72f, 1.11f, -1f, 1.62f, -1f)
                curveToRelative(0.5f, 0f, 1.1f, 0.28f, 1.62f, 1f)
                close()
                moveTo(4f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineTo(18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(14.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(13.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-15f)
                close()
                moveToRelative(8.5f, 12f)
                curveToRelative(2.2f, 0f, 4f, -2.46f, 4f, -5.5f)
                reflectiveCurveToRelative(-1.8f, -5.5f, -4f, -5.5f)
                reflectiveCurveToRelative(-4f, 2.46f, -4f, 5.5f)
                reflectiveCurveToRelative(1.8f, 5.5f, 4f, 5.5f)
                close()
            }
        }.build()
        return _BookTheta24!!
    }

@Suppress("ObjectPropertyName")
private var _BookTheta24: ImageVector? = null
