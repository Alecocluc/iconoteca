package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FindReplace: ImageVector
    get() {
        if (_FindReplace != null) {
            return _FindReplace!!
        }
        _FindReplace = ImageVector.Builder(
            name = "FindReplace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                curveToRelative(1.38f, 0f, 2.63f, 0.56f, 3.54f, 1.46f)
                lineTo(12f, 10f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                lineToRelative(-2.05f, 2.05f)
                arcTo(6.976f, 6.976f, 0f, false, false, 11f, 4f)
                curveToRelative(-3.53f, 0f, -6.43f, 2.61f, -6.92f, 6f)
                horizontalLineTo(6.1f)
                arcTo(5f, 5f, 0f, false, true, 11f, 6f)
                close()
                moveToRelative(5.64f, 9.14f)
                arcTo(6.89f, 6.89f, 0f, false, false, 17.92f, 12f)
                horizontalLineTo(15.9f)
                arcToRelative(5f, 5f, 0f, false, true, -4.9f, 4f)
                curveToRelative(-1.38f, 0f, -2.63f, -0.56f, -3.54f, -1.46f)
                lineTo(10f, 12f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                lineToRelative(2.05f, -2.05f)
                arcTo(6.976f, 6.976f, 0f, false, false, 11f, 18f)
                curveToRelative(1.55f, 0f, 2.98f, -0.51f, 4.14f, -1.36f)
                lineTo(20f, 21.49f)
                lineTo(21.49f, 20f)
                lineToRelative(-4.85f, -4.86f)
                close()
            }
        }.build()
        return _FindReplace!!
    }

@Suppress("ObjectPropertyName")
private var _FindReplace: ImageVector? = null
