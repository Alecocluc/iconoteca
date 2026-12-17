package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BrunchDining: ImageVector
    get() {
        if (_BrunchDining != null) {
            return _BrunchDining!!
        }
        _BrunchDining = ImageVector.Builder(
            name = "BrunchDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.47f)
                curveToRelative(0f, 0.95f, 0.37f, 1.89f, 1.03f, 2.6f)
                curveToRelative(0.63f, -0.71f, 0.97f, -1.61f, 0.97f, -2.56f)
                verticalLineTo(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 21.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.49f, 0.5f)
                horizontalLineToRelative(13.02f)
                curveToRelative(0.27f, 0f, 0.49f, -0.22f, 0.49f, -0.5f)
                verticalLineTo(20f)
                horizontalLineTo(2f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(18.47f, -6.05f)
                arcTo(5.796f, 5.796f, 0f, false, false, 22f, 11.51f)
                verticalLineTo(2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(9.47f)
                curveToRelative(0f, 1.48f, 0.58f, 2.92f, 1.6f, 4f)
                lineToRelative(0.4f, 0.42f)
                verticalLineTo(22f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4.03f)
                lineToRelative(0.47f, -0.52f)
                close()
                moveTo(18f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(1.03f, 10.07f)
                arcToRelative(3.893f, 3.893f, 0f, false, true, -1.03f, -2.6f)
                verticalLineTo(10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.51f)
                curveToRelative(0f, 0.95f, -0.34f, 1.85f, -0.97f, 2.56f)
                close()
                moveTo(15.5f, 16f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(2.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _BrunchDining!!
    }

@Suppress("ObjectPropertyName")
private var _BrunchDining: ImageVector? = null
