package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AddToDrive: ImageVector
    get() {
        if (_AddToDrive != null) {
            return _AddToDrive!!
        }
        _AddToDrive = ImageVector.Builder(
            name = "AddToDrive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 11f)
                curveToRelative(0.17f, 0f, 0.33f, 0.01f, 0.49f, 0.02f)
                lineTo(15f, 3f)
                horizontalLineTo(9f)
                lineToRelative(5.68f, 9.84f)
                arcTo(5.986f, 5.986f, 0f, false, true, 19f, 11f)
                close()
                moveTo(8.15f, 4.52f)
                lineTo(2f, 15.5f)
                lineTo(5f, 21f)
                lineToRelative(6.33f, -10.97f)
                close()
                moveTo(13.2f, 15.5f)
                horizontalLineTo(9.9f)
                lineTo(6.73f, 21f)
                horizontalLineToRelative(7.81f)
                arcTo(5.93f, 5.93f, 0f, false, true, 13f, 17f)
                curveToRelative(0f, -0.52f, 0.07f, -1.02f, 0.2f, -1.5f)
                close()
                moveToRelative(6.8f, 0.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _AddToDrive!!
    }

@Suppress("ObjectPropertyName")
private var _AddToDrive: ImageVector? = null
