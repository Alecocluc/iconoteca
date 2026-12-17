package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SportsHockey: ImageVector
    get() {
        if (_SportsHockey != null) {
            return _SportsHockey!!
        }
        _SportsHockey = ImageVector.Builder(
            name = "SportsHockey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 17f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveToRelative(7f, -1f)
                horizontalLineTo(5f)
                verticalLineToRelative(4f)
                lineToRelative(4.69f, -0.01f)
                curveToRelative(0.38f, 0f, 0.72f, -0.21f, 0.89f, -0.55f)
                lineToRelative(0.87f, -1.9f)
                lineToRelative(-1.59f, -3.48f)
                lineTo(9f, 16f)
                close()
                moveToRelative(12.71f, 0.29f)
                arcTo(0.997f, 0.997f, 0f, false, false, 21f, 16f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, -0.11f, -0.53f, -0.29f, -0.71f)
                close()
                moveToRelative(-8.11f, -3.45f)
                lineTo(17.65f, 4f)
                horizontalLineTo(14.3f)
                lineToRelative(-1.76f, 3.97f)
                lineToRelative(-0.49f, 1.1f)
                lineToRelative(-0.05f, 0.14f)
                lineTo(9.7f, 4f)
                horizontalLineTo(6.35f)
                lineToRelative(4.05f, 8.84f)
                lineToRelative(1.52f, 3.32f)
                lineToRelative(0.08f, 0.18f)
                lineToRelative(1.42f, 3.1f)
                curveToRelative(0.17f, 0.34f, 0.51f, 0.55f, 0.89f, 0.55f)
                lineTo(19f, 20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-4f)
                lineToRelative(-1.4f, -3.16f)
                close()
            }
        }.build()
        return _SportsHockey!!
    }

@Suppress("ObjectPropertyName")
private var _SportsHockey: ImageVector? = null
