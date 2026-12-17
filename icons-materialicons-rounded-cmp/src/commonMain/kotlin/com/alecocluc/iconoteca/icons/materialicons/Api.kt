package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Api: ImageVector
    get() {
        if (_Api != null) {
            return _Api!!
        }
        _Api = ImageVector.Builder(
            name = "Api",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 13f)
                curveToRelative(-0.56f, 0.56f, -1.45f, 0.56f, -2f, 0.01f)
                verticalLineTo(13f)
                curveToRelative(-0.55f, -0.55f, -0.55f, -1.44f, 0f, -1.99f)
                verticalLineTo(11f)
                curveToRelative(0.55f, -0.55f, 1.44f, -0.55f, 1.99f, 0f)
                horizontalLineTo(13f)
                curveToRelative(0.55f, 0.55f, 0.55f, 1.45f, 0f, 2f)
                close()
                moveToRelative(-1f, -7f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(2.5f, -2.5f)
                lineToRelative(-3.2f, -3.2f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineToRelative(-3.2f, 3.2f)
                lineToRelative(2.5f, 2.5f)
                lineTo(12f, 6f)
                close()
                moveToRelative(-6f, 6f)
                lineToRelative(2.12f, -2.12f)
                lineToRelative(-2.5f, -2.5f)
                lineToRelative(-3.2f, 3.2f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(3.2f, 3.2f)
                lineToRelative(2.5f, -2.5f)
                lineTo(6f, 12f)
                close()
                moveToRelative(12f, 0f)
                lineToRelative(-2.12f, 2.12f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(3.2f, -3.2f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0f, -2.83f)
                lineToRelative(-3.2f, -3.2f)
                lineToRelative(-2.5f, 2.5f)
                lineTo(18f, 12f)
                close()
                moveToRelative(-6f, 6f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(-2.5f, 2.5f)
                lineToRelative(3.2f, 3.2f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(3.2f, -3.2f)
                lineToRelative(-2.5f, -2.5f)
                lineTo(12f, 18f)
                close()
            }
        }.build()
        return _Api!!
    }

@Suppress("ObjectPropertyName")
private var _Api: ImageVector? = null
