package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BuildingColumns: ImageVector
    get() {
        if (_BuildingColumns != null) {
            return _BuildingColumns!!
        }
        _BuildingColumns = ImageVector.Builder(
            name = "BuildingColumns",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(271.9f, 20.2f)
                curveToRelative(-9.8f, -5.6f, -21.9f, -5.6f, -31.8f, 0f)
                lineToRelative(-224f, 128f)
                curveToRelative(-12.6f, 7.2f, -18.8f, 22f, -15.1f, 36f)
                reflectiveCurveTo(17.5f, 208f, 32f, 208f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 208f)
                lineToRelative(0f, 0f)
                lineToRelative(-51.2f, 38.4f)
                curveTo(4.7f, 460.4f, 0f, 469.9f, 0f, 480f)
                curveTo(0f, 497.7f, 14.3f, 512f, 32f, 512f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -10.1f, -4.7f, -19.6f, -12.8f, -25.6f)
                lineToRelative(-51.2f, -38.4f)
                lineToRelative(0f, -208f)
                lineToRelative(32f, 0f)
                curveToRelative(14.5f, 0f, 27.2f, -9.8f, 30.9f, -23.8f)
                reflectiveCurveToRelative(-2.5f, -28.8f, -15.1f, -36f)
                lineToRelative(-224f, -128f)
                close()
                moveTo(400f, 208f)
                lineToRelative(0f, 208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(-112f, 0f)
                lineToRelative(0f, 208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(-112f, 0f)
                lineToRelative(0f, 208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(64f, 0f)
                close()
                moveTo(256f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _BuildingColumns!!
    }

@Suppress("ObjectPropertyName")
private var _BuildingColumns: ImageVector? = null
