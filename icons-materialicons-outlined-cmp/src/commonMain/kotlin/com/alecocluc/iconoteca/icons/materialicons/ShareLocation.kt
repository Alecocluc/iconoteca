package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ShareLocation: ImageVector
    get() {
        if (_ShareLocation != null) {
            return _ShareLocation!!
        }
        _ShareLocation = ImageVector.Builder(
            name = "ShareLocation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.02f, 19.93f)
                verticalLineToRelative(2.02f)
                curveToRelative(2.01f, -0.2f, 3.84f, -1f, 5.32f, -2.21f)
                lineToRelative(-1.42f, -1.43f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, -3.9f, 1.62f)
                close()
                moveTo(4.03f, 12f)
                curveToRelative(0f, -4.05f, 3.03f, -7.41f, 6.95f, -7.93f)
                verticalLineTo(2.05f)
                curveTo(5.95f, 2.58f, 2.03f, 6.84f, 2.03f, 12f)
                curveToRelative(0f, 5.16f, 3.92f, 9.42f, 8.95f, 9.95f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-3.92f, -0.52f, -6.95f, -3.88f, -6.95f, -7.93f)
                close()
                moveToRelative(15.92f, -1f)
                horizontalLineToRelative(2.02f)
                curveToRelative(-0.2f, -2.01f, -1f, -3.84f, -2.21f, -5.32f)
                lineToRelative(-1.43f, 1.43f)
                curveToRelative(0.86f, 1.1f, 1.44f, 2.43f, 1.62f, 3.89f)
                close()
                moveToRelative(-1.61f, -6.74f)
                arcToRelative(9.981f, 9.981f, 0f, false, false, -5.32f, -2.21f)
                verticalLineToRelative(2.02f)
                curveToRelative(1.46f, 0.18f, 2.79f, 0.76f, 3.9f, 1.62f)
                lineToRelative(1.42f, -1.43f)
                close()
                moveToRelative(-0.01f, 12.64f)
                lineToRelative(1.43f, 1.42f)
                arcTo(9.949f, 9.949f, 0f, false, false, 21.97f, 13f)
                horizontalLineToRelative(-2.02f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, -1.62f, 3.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 11.1f)
                curveTo(16f, 8.61f, 14.1f, 7f, 12f, 7f)
                reflectiveCurveToRelative(-4f, 1.61f, -4f, 4.1f)
                curveToRelative(0f, 1.66f, 1.33f, 3.63f, 4f, 5.9f)
                curveToRelative(2.67f, -2.27f, 4f, -4.24f, 4f, -5.9f)
                close()
                moveToRelative(-4f, 0.9f)
                arcToRelative(1.071f, 1.071f, 0f, false, true, 0f, -2.14f)
                arcTo(1.071f, 1.071f, 0f, false, true, 12f, 12f)
                close()
            }
        }.build()
        return _ShareLocation!!
    }

@Suppress("ObjectPropertyName")
private var _ShareLocation: ImageVector? = null
