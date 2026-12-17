package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zenbrowser: ImageVector
    get() {
        if (_Zenbrowser != null) {
            return _Zenbrowser!!
        }
        _Zenbrowser = ImageVector.Builder(
            name = "Zenbrowser",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 12f)
                curveToRelative(0f, 6.627f, -5.373f, 12f, -12f, 12f)
                reflectiveCurveTo(0f, 18.627f, 0f, 12f)
                reflectiveCurveTo(5.373f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.373f, 12f, 12f)
                close()
                moveToRelative(-12f, 9.846f)
                curveToRelative(5.438f, 0f, 9.846f, -4.408f, 9.846f, -9.846f)
                reflectiveCurveTo(17.438f, 2.154f, 12f, 2.154f)
                reflectiveCurveTo(2.154f, 6.562f, 2.154f, 12f)
                reflectiveCurveTo(6.562f, 21.846f, 12f, 21.846f)
                close()
                moveTo(20f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-8f, 6.462f)
                arcToRelative(6.462f, 6.462f, 0f, true, false, 0f, -12.924f)
                arcToRelative(6.462f, 6.462f, 0f, false, false, 0f, 12.924f)
                close()
                moveToRelative(0f, -1.847f)
                arcToRelative(4.615f, 4.615f, 0f, true, false, 0f, -9.23f)
                arcToRelative(4.615f, 4.615f, 0f, false, false, 0f, 9.23f)
                close()
                moveTo(15.692f, 12f)
                arcToRelative(3.692f, 3.692f, 0f, true, true, -7.384f, 0f)
                arcToRelative(3.692f, 3.692f, 0f, false, true, 7.384f, 0f)
                close()
            }
        }.build()
        return _Zenbrowser!!
    }

@Suppress("ObjectPropertyName")
private var _Zenbrowser: ImageVector? = null
