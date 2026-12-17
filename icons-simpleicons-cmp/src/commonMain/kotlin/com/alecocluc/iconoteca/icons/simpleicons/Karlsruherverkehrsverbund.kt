package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Karlsruherverkehrsverbund: ImageVector
    get() {
        if (_Karlsruherverkehrsverbund != null) {
            return _Karlsruherverkehrsverbund!!
        }
        _Karlsruherverkehrsverbund = ImageVector.Builder(
            name = "Karlsruherverkehrsverbund",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.91f, 6.089f)
                curveToRelative(-2.491f, 2.4f, -6.153f, 4.238f, -11.265f, 4.3f)
                lineToRelative(-0.397f, 1.745f)
                horizontalLineToRelative(22.316f)
                lineTo(24f, 10.388f)
                horizontalLineTo(9.309f)
                curveToRelative(2.984f, -1.01f, 4.688f, -2.676f, 6.56f, -4.3f)
                close()
                moveToRelative(10.45f, 6.721f)
                curveToRelative(-5.723f, 0.013f, -8.441f, 2.712f, -10.095f, 5.101f)
                horizontalLineToRelative(2.49f)
                curveToRelative(2.6f, -3.296f, 5.827f, -3.428f, 7.196f, -3.442f)
                close()
                moveToRelative(-22.307f, 0.475f)
                lineTo(0f, 17.887f)
                horizontalLineToRelative(1.236f)
                lineToRelative(0.488f, -2.173f)
                lineToRelative(1.097f, 2.173f)
                horizontalLineTo(4.27f)
                lineToRelative(-1.34f, -2.368f)
                lineToRelative(2.23f, -2.234f)
                horizontalLineTo(3.575f)
                lineToRelative(-1.723f, 1.869f)
                lineToRelative(0.436f, -1.87f)
                close()
                moveToRelative(4.237f, 0f)
                lineToRelative(0.509f, 4.602f)
                horizontalLineToRelative(1.517f)
                lineToRelative(2.63f, -4.602f)
                horizontalLineToRelative(-1.32f)
                lineToRelative(-1.852f, 3.463f)
                lineToRelative(-0.265f, -3.463f)
                close()
                moveToRelative(4.89f, 0f)
                lineToRelative(0.503f, 4.602f)
                horizontalLineToRelative(1.54f)
                lineToRelative(2.62f, -4.602f)
                horizontalLineToRelative(-1.32f)
                lineToRelative(-1.852f, 3.463f)
                lineToRelative(-0.268f, -3.463f)
                close()
            }
        }.build()
        return _Karlsruherverkehrsverbund!!
    }

@Suppress("ObjectPropertyName")
private var _Karlsruherverkehrsverbund: ImageVector? = null
