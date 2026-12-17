package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TakeoutDining: ImageVector
    get() {
        if (_TakeoutDining != null) {
            return _TakeoutDining!!
        }
        _TakeoutDining = ImageVector.Builder(
            name = "TakeoutDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.29f, 6.75f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-0.89f, 0.88f)
                lineToRelative(0.03f, -0.56f)
                lineToRelative(-3.46f, -3.48f)
                curveToRelative(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f)
                horizontalLineToRelative(-4.3f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.21f, -1.42f, 0.59f)
                lineTo(4.97f, 7.07f)
                lineToRelative(0.03f, 0.5f)
                lineToRelative(-0.89f, -0.87f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -1.39f, 0.01f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0.02f, 1.4f)
                lineTo(4.66f, 10f)
                horizontalLineToRelative(14.69f)
                lineToRelative(1.92f, -1.84f)
                curveToRelative(0.4f, -0.38f, 0.41f, -1.02f, 0.02f, -1.41f)
                close()
                moveToRelative(-15.5f, 11.4f)
                curveToRelative(0.08f, 1.04f, 0.95f, 1.85f, 2f, 1.85f)
                horizontalLineToRelative(8.43f)
                curveToRelative(1.05f, 0f, 1.92f, -0.81f, 1.99f, -1.85f)
                lineToRelative(0.49f, -6.6f)
                horizontalLineTo(5.3f)
                lineToRelative(0.49f, 6.6f)
                close()
            }
        }.build()
        return _TakeoutDining!!
    }

@Suppress("ObjectPropertyName")
private var _TakeoutDining: ImageVector? = null
