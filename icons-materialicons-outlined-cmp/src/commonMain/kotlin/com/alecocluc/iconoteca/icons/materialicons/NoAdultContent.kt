package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NoAdultContent: ImageVector
    get() {
        if (_NoAdultContent != null) {
            return _NoAdultContent!!
        }
        _NoAdultContent = ImageVector.Builder(
            name = "NoAdultContent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -1.85f, 0.63f, -3.54f, 1.69f, -4.9f)
                lineTo(7.59f, 9f)
                horizontalLineToRelative(2.83f)
                lineTo(7.1f, 5.69f)
                arcTo(7.924f, 7.924f, 0f, false, true, 12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                curveToRelative(0f, 1.85f, -0.63f, 3.54f, -1.69f, 4.9f)
                lineToRelative(-1.9f, -1.9f)
                horizontalLineToRelative(-2.83f)
                lineToRelative(3.31f, 3.31f)
                arcTo(7.874f, 7.874f, 0f, false, true, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.25f, 14f)
                lineToRelative(-1.5f, -2f)
                lineToRelative(1.5f, -2f)
                horizontalLineToRelative(-1.5f)
                lineTo(12f, 11f)
                lineToRelative(-0.75f, -1f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(1.5f, 2f)
                lineToRelative(-1.5f, 2f)
                horizontalLineToRelative(1.5f)
                lineToRelative(0.75f, -1f)
                lineToRelative(0.75f, 1f)
                close()
                moveTo(8f, 10f)
                lineToRelative(-0.75f, 1f)
                lineToRelative(-0.75f, -1f)
                horizontalLineTo(5f)
                lineToRelative(1.5f, 2f)
                lineTo(5f, 14f)
                horizontalLineToRelative(1.5f)
                lineToRelative(0.75f, -1f)
                lineTo(8f, 14f)
                horizontalLineToRelative(1.5f)
                lineTo(8f, 12f)
                lineToRelative(1.5f, -2f)
                close()
                moveToRelative(8f, 4f)
                lineToRelative(0.75f, -1f)
                lineToRelative(0.75f, 1f)
                horizontalLineTo(19f)
                lineToRelative(-1.5f, -2f)
                lineToRelative(1.5f, -2f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(-0.75f, 1f)
                lineToRelative(-0.75f, -1f)
                horizontalLineToRelative(-1.5f)
                lineToRelative(1.5f, 2f)
                lineToRelative(-1.5f, 2f)
                close()
            }
        }.build()
        return _NoAdultContent!!
    }

@Suppress("ObjectPropertyName")
private var _NoAdultContent: ImageVector? = null
