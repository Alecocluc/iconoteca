package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlegemini: ImageVector
    get() {
        if (_Googlegemini != null) {
            return _Googlegemini!!
        }
        _Googlegemini = ImageVector.Builder(
            name = "Googlegemini",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.04f, 19.32f)
                quadTo(12f, 21.51f, 12f, 24f)
                quadToRelative(0f, -2.49f, 0.93f, -4.68f)
                quadToRelative(0.96f, -2.19f, 2.58f, -3.81f)
                reflectiveQuadToRelative(3.81f, -2.55f)
                quadTo(21.51f, 12f, 24f, 12f)
                quadToRelative(-2.49f, 0f, -4.68f, -0.93f)
                arcToRelative(12.3f, 12.3f, 0f, false, true, -3.81f, -2.58f)
                arcToRelative(12.3f, 12.3f, 0f, false, true, -2.58f, -3.81f)
                quadTo(12f, 2.49f, 12f, 0f)
                quadToRelative(0f, 2.49f, -0.96f, 4.68f)
                quadToRelative(-0.93f, 2.19f, -2.55f, 3.81f)
                arcToRelative(12.3f, 12.3f, 0f, false, true, -3.81f, 2.58f)
                quadTo(2.49f, 12f, 0f, 12f)
                quadToRelative(2.49f, 0f, 4.68f, 0.96f)
                quadToRelative(2.19f, 0.93f, 3.81f, 2.55f)
                reflectiveQuadToRelative(2.55f, 3.81f)
            }
        }.build()
        return _Googlegemini!!
    }

@Suppress("ObjectPropertyName")
private var _Googlegemini: ImageVector? = null
