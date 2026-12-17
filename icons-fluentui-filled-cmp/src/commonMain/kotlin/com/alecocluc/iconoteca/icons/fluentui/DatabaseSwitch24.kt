package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseSwitch24: ImageVector
    get() {
        if (_DatabaseSwitch24 != null) {
            return _DatabaseSwitch24!!
        }
        _DatabaseSwitch24 = ImageVector.Builder(
            name = "DatabaseSwitch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(4.42f, 0f, 8f, -1.8f, 8f, -4f)
                reflectiveCurveToRelative(-3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.8f, -8f, 4f)
                reflectiveCurveToRelative(3.58f, 4f, 8f, 4f)
                close()
                moveToRelative(6.33f, 0.17f)
                curveToRelative(0.59f, -0.3f, 1.17f, -0.67f, 1.67f, -1.12f)
                verticalLineToRelative(6.47f)
                arcTo(1.75f, 1.75f, 0f, false, false, 18.17f, 18f)
                horizontalLineToRelative(-2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.82f, -1.98f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 2.47f)
                lineToRelative(1f, 1f)
                curveTo(7.32f, 21.87f, 4f, 20.13f, 4f, 18f)
                verticalLineTo(9.05f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.83f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(2.4f, 0f, 4.63f, -0.48f, 6.33f, -1.33f)
                close()
                moveToRelative(-3.55f, 6.55f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineTo(13.56f, 19f)
                horizontalLineToRelative(6.88f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.07f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.07f)
                lineToRelative(1.22f, -1.22f)
                horizontalLineToRelative(-6.88f)
                lineToRelative(1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.29f, 0.77f, -0.29f, 1.06f, 0f)
                close()
            }
        }.build()
        return _DatabaseSwitch24!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseSwitch24: ImageVector? = null
