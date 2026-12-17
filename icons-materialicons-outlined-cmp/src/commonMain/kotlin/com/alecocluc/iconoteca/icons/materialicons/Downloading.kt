package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Downloading: ImageVector
    get() {
        if (_Downloading != null) {
            return _Downloading!!
        }
        _Downloading = ImageVector.Builder(
            name = "Downloading",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.32f, 4.26f)
                arcTo(9.949f, 9.949f, 0f, false, false, 13f, 2.05f)
                verticalLineToRelative(2.02f)
                curveToRelative(1.46f, 0.18f, 2.79f, 0.76f, 3.9f, 1.62f)
                lineToRelative(1.42f, -1.43f)
                close()
                moveTo(19.93f, 11f)
                horizontalLineToRelative(2.02f)
                curveToRelative(-0.2f, -2.01f, -1f, -3.84f, -2.21f, -5.32f)
                lineTo(18.31f, 7.1f)
                arcToRelative(7.941f, 7.941f, 0f, false, true, 1.62f, 3.9f)
                close()
                moveToRelative(-1.62f, 5.9f)
                lineToRelative(1.43f, 1.43f)
                arcToRelative(9.981f, 9.981f, 0f, false, false, 2.21f, -5.32f)
                horizontalLineToRelative(-2.02f)
                arcToRelative(7.945f, 7.945f, 0f, false, true, -1.62f, 3.89f)
                close()
                moveTo(13f, 19.93f)
                verticalLineToRelative(2.02f)
                curveToRelative(2.01f, -0.2f, 3.84f, -1f, 5.32f, -2.21f)
                lineToRelative(-1.43f, -1.43f)
                curveToRelative(-1.1f, 0.86f, -2.43f, 1.44f, -3.89f, 1.62f)
                close()
                moveToRelative(2.59f, -9.34f)
                lineTo(13f, 13.17f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6.17f)
                lineToRelative(-2.59f, -2.59f)
                lineTo(7f, 12f)
                lineToRelative(5f, 5f)
                lineToRelative(5f, -5f)
                lineToRelative(-1.41f, -1.41f)
                close()
                moveTo(11f, 19.93f)
                verticalLineToRelative(2.02f)
                curveToRelative(-5.05f, -0.5f, -9f, -4.76f, -9f, -9.95f)
                reflectiveCurveToRelative(3.95f, -9.45f, 9f, -9.95f)
                verticalLineToRelative(2.02f)
                curveTo(7.05f, 4.56f, 4f, 7.92f, 4f, 12f)
                reflectiveCurveToRelative(3.05f, 7.44f, 7f, 7.93f)
                close()
            }
        }.build()
        return _Downloading!!
    }

@Suppress("ObjectPropertyName")
private var _Downloading: ImageVector? = null
