package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TypeSpecimen: ImageVector
    get() {
        if (_TypeSpecimen != null) {
            return _TypeSpecimen!!
        }
        _TypeSpecimen = ImageVector.Builder(
            name = "TypeSpecimen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(6f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                close()
                moveToRelative(-5.37f, 12.5f)
                lineToRelative(-0.8f, -2.3f)
                horizontalLineTo(12.2f)
                lineToRelative(-0.82f, 2.3f)
                horizontalLineTo(9.81f)
                lineToRelative(3.38f, -9f)
                horizontalLineToRelative(1.61f)
                lineToRelative(3.38f, 9f)
                horizontalLineToRelative(-1.55f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.96f, 7.17f)
                lineToRelative(-1.31f, 3.72f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.3f, -3.72f)
                close()
            }
        }.build()
        return _TypeSpecimen!!
    }

@Suppress("ObjectPropertyName")
private var _TypeSpecimen: ImageVector? = null
