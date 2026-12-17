package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Scala: ImageVector
    get() {
        if (_Scala != null) {
            return _Scala!!
        }
        _Scala = ImageVector.Builder(
            name = "Scala",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.589f, 24f)
                curveToRelative(4.537f, 0f, 13.81f, -1.516f, 14.821f, -3f)
                verticalLineToRelative(-5.729f)
                curveToRelative(-0.957f, 1.408f, -10.284f, 2.912f, -14.821f, 2.912f)
                verticalLineTo(24f)
                close()
                moveTo(4.589f, 16.365f)
                curveToRelative(4.537f, 0f, 13.81f, -1.516f, 14.821f, -3f)
                verticalLineTo(7.636f)
                curveToRelative(-0.957f, 1.408f, -10.284f, 2.912f, -14.821f, 2.912f)
                verticalLineToRelative(5.817f)
                close()
                moveTo(4.589f, 8.729f)
                curveToRelative(4.537f, 0f, 13.81f, -1.516f, 14.821f, -3f)
                verticalLineTo(0f)
                curveTo(18.453f, 1.408f, 9.126f, 2.912f, 4.589f, 2.912f)
                verticalLineToRelative(5.817f)
                close()
            }
        }.build()
        return _Scala!!
    }

@Suppress("ObjectPropertyName")
private var _Scala: ImageVector? = null
