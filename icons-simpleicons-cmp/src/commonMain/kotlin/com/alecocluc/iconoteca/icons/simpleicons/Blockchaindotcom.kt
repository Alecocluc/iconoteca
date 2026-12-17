package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Blockchaindotcom: ImageVector
    get() {
        if (_Blockchaindotcom != null) {
            return _Blockchaindotcom!!
        }
        _Blockchaindotcom = ImageVector.Builder(
            name = "Blockchaindotcom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.8285f, 6.6117f)
                lineToRelative(-5.52f, -5.535f)
                arcToRelative(3.1352f, 3.1352f, 0f, false, false, -4.5f, 0f)
                lineToRelative(-5.535f, 5.535f)
                lineToRelative(7.755f, 3.87f)
                close()
                moveToRelative(2.118f, 2.235f)
                lineToRelative(1.095f, 1.095f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 0f, 4.5f)
                lineTo(14.22f, 23.3502f)
                arcToRelative(2.6846f, 2.6846f, 0f, false, true, -0.72f, 0.525f)
                verticalLineTo(13.0767f)
                close()
                moveToRelative(-19.893f, 0f)
                lineToRelative(-1.095f, 1.095f)
                arcToRelative(3.1198f, 3.1198f, 0f, false, false, 0f, 4.5f)
                lineTo(9.78f, 23.3502f)
                curveToRelative(0.2091f, 0.214f, 0.4525f, 0.3914f, 0.72f, 0.525f)
                verticalLineTo(13.0767f)
                close()
            }
        }.build()
        return _Blockchaindotcom!!
    }

@Suppress("ObjectPropertyName")
private var _Blockchaindotcom: ImageVector? = null
