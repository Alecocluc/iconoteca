package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Chatwoot: ImageVector
    get() {
        if (_Chatwoot != null) {
            return _Chatwoot!!
        }
        _Chatwoot = ImageVector.Builder(
            name = "Chatwoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                curveToRelative(0f, 6.629f, 5.371f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.371f, 12f, -12f)
                reflectiveCurveTo(18.629f, 0f, 12f, 0f)
                reflectiveCurveTo(0f, 5.371f, 0f, 12f)
                moveToRelative(17.008f, 5.29f)
                horizontalLineTo(11.44f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, -5.562f, -5.567f)
                arcTo(5.57f, 5.57f, 0f, false, true, 11.44f, 6.16f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 5.567f, 5.563f)
                close()
            }
        }.build()
        return _Chatwoot!!
    }

@Suppress("ObjectPropertyName")
private var _Chatwoot: ImageVector? = null
